Feature: Summarize airline booking prices

  Scenario: Count bookings and total fares for each airline
    Given an input CSV containing these bookings:
      | booking_id | airline_code | fare_eur |
      | B002       | LH           | 80.25    |
      | B001       | AF           | 100.00   |
      | B003       | AF           | 150.50   |
    When I process the bookings
    Then the output CSV should contain these rows in order:
      | airline_code | booking_count | total_fare_eur |
      | AF           | 2             | 250.50         |
      | LH           | 1             | 80.25          |
