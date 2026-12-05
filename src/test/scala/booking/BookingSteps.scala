package booking

import io.cucumber.datatable.DataTable
import io.cucumber.java.After
import io.cucumber.java.en.{Given, Then, When}

import java.nio.charset.StandardCharsets.UTF_8
import java.nio.file.Files
import scala.jdk.CollectionConverters._

class BookingSteps {
  private val folder = Files.createTempDirectory("booking-scenario-")
  private val input = folder.resolve("bookings.csv")
  private val output = folder.resolve("summary.csv")

  private def csvLines(table: DataTable): List[String] =
    table.asLists(classOf[String]).asScala.toList.map { row =>
      row.asScala.mkString(",")
    }

  @Given("an input CSV containing these bookings:")
  def writeBookings(table: DataTable): Unit = {
    Files.write(input, csvLines(table).asJava, UTF_8)
  }

  @When("I process the bookings")
  def processBookings(): Unit = {
    BookingApp.process(input, output)
  }

  @Then("the output CSV should contain these rows in order:")
  def checkOutput(table: DataTable): Unit = {
    val expected = csvLines(table)
    val actual = Files.readAllLines(output, UTF_8).asScala.toList
    assert(actual == expected, s"Expected $expected but found $actual")
  }

  @After
  def cleanUp(): Unit = {
    Files.deleteIfExists(output)
    Files.deleteIfExists(input)
    Files.deleteIfExists(folder)
  }
}