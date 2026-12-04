package booking

case class Booking(bookingId: String, airlineCode: String, fareEur: BigDecimal)
case class AirlineTotal(airlineCode: String, bookingCount: Int, totalFareEur: BigDecimal)

object BookingPrices {
  def summarize(bookings: List[Booking]): List[AirlineTotal] = {
    bookings
      .groupBy(_.airlineCode)
      .map { case (airlineCode, rows) =>
        AirlineTotal(airlineCode, rows.size, rows.map(_.fareEur).sum)
      }
      .toList
      .sortBy(_.airlineCode)
  }
}

