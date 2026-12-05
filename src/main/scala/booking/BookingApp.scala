package booking

import java.nio.charset.StandardCharsets.UTF_8
import java.nio.file.{Files, Path}
import scala.jdk.CollectionConverters._

object BookingApp {
  def main(args: Array[String]): Unit = {
    require(args.length == 2, "Usage: BookingApp <input.csv> <output.csv>")
    process(Path.of(args(0)), Path.of(args(1)))
  }

  def process(input: Path, output: Path): Unit = {
    val lines = Files.readAllLines(input, UTF_8).asScala.toList
    require(
      lines.headOption.contains("booking_id,airline_code,fare_eur"),
      "Expected CSV header: booking_id,airline_code,fare_eur"
    )

    val bookings = lines.tail.map { line =>
      line.split(",", -1).map(_.trim) match {
        case Array(id, airline, fare) =>
          Booking(id, airline, BigDecimal(fare))
        case _ =>
          throw new IllegalArgumentException(s"Expected three CSV fields in: $line")
      }
    }

    val rows = BookingPrices.summarize(bookings).map { total =>
      val fare = total.totalFareEur.bigDecimal.setScale(2).toPlainString
      s"${total.airlineCode},${total.bookingCount},$fare"
    }

    val header = "airline_code,booking_count,total_fare_eur"
    Files.write(output, (header :: rows).asJava, UTF_8)
  }
}