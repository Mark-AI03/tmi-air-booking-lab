package booking

import org.scalatest.funsuite.AnyFunSuite

class BookingPricesSpec extends AnyFunSuite {
  test("summarize counts bookings and totals fares in airline-code order") {
    val bookings = List(
      Booking("B002", "LH", BigDecimal("80.25")),
      Booking("B001", "AF", BigDecimal("100.00")),
      Booking("B003", "AF", BigDecimal("150.50"))
    )

    val expected = List(
      AirlineTotal("AF", 2, BigDecimal("250.50")),
      AirlineTotal("LH", 1, BigDecimal("80.25"))
    )

    assert(BookingPrices.summarize(bookings) == expected)
  }
}