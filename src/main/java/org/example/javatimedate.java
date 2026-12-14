package org.example;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;
public class javatimedate {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter INPUT_DATE =
            DateTimeFormatter.ofPattern("MM/dd/uuuu");
    private static final DateTimeFormatter INPUT_TIME =
            DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter SHORT_DATE =
            DateTimeFormatter.ofPattern("MM/dd/uuuu");
    private static final DateTimeFormatter LONG_DATE =
            DateTimeFormatter.ofPattern("EEEE, MMMM d, uuuu");
    private static final DateTimeFormatter MEETING_FORMAT =
            DateTimeFormatter.ofPattern("EEEE, MMMM d, uuuu h:mm a");
    public static void main(String[] args) {
        boolean running = true;
        System.out.println("Welcome to Java Time Explorer!");
        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();
            printDivider();
            switch (choice) {
                case "1":
                    showCurrentDateAndTime();
                    break;
                case "2":
                    formatDate();
                    break;
                case "3":
                    parseDate();
                    break;
                case "4":
                    calculateDateDifference();
                    break;
                case "5":
                    countdownToFutureDate();
                    break;
                case "6":
                    calculateTimeDuration();
                    break;
                case "7":
                    convertTimeZones();
                    break;
                case "8":
                    showInstantTimestamp();
                    break;
                case "9":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println(
                            "Invalid menu option. Please choose 1 through 9."
                    );
            }
            if (running) {
                System.out.println();
                System.out.println("Press Enter to return to the menu.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
    public static void printMenu() {
        System.out.println();
        System.out.println("Java Time Explorer");
        printDivider();
        System.out.println("1. Show current date and time");
        System.out.println("2. Format a date");
        System.out.println("3. Parse a date from text");
        System.out.println("4. Calculate age or event difference");
        System.out.println("5. Countdown to a future date");
        System.out.println("6. Calculate time duration");
        System.out.println("7. Convert time zones");
        System.out.println("8. Show current timestamp");
        System.out.println("9. Exit");
        printDivider();
    }
    public static void printDivider() {
        System.out.println("------------------------------");
    }
    public static void showCurrentDateAndTime() {

        LocalDate currentDate = LocalDate.now();
        LocalTime currentTime = LocalTime.now();
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println("Current Date and Time");
        printDivider();
        System.out.println("Current Date: " + currentDate);
        System.out.println(
                "Current Time: " +
                        currentTime.format(
                                DateTimeFormatter.ofPattern("HH:mm:ss")
                        )
        );

        System.out.println(
                "Current Date and Time: " + currentDateTime
        );
    }
    public static void formatDate() {
        LocalDate date = readDate(
                "Enter a date using MM/dd/yyyy format: "
        );

        if (date == null) {
            return;
        }

        DateTimeFormatter defaultFormat =
                DateTimeFormatter.ISO_LOCAL_DATE;

        System.out.println("Date Formatting");
        printDivider();

        System.out.println(
                "Default Format: " + date.format(defaultFormat)
        );
        System.out.println(
                "Short Format: " + date.format(SHORT_DATE)
        );
        System.out.println(
                "Long Format: " + date.format(LONG_DATE)
        );
    }
    public static void parseDate() {

        System.out.println("Date Parsing");
        printDivider();

        LocalDate date = readDate(
                "Enter a date using MM/dd/yyyy format: "
        );
        if (date == null) {
            return;
        }

        System.out.println(
                "You entered: " + date.format(LONG_DATE)
        );
    }

    public static void calculateDateDifference() {

        System.out.println("Age or Event Difference Calculator");
        printDivider();

        LocalDate pastDate = readDate(
                "Enter a past date using MM/dd/yyyy format: "
        );

        if (pastDate == null) {
            return;
        }

        LocalDate today = LocalDate.now();

        if (pastDate.isAfter(today)) {
            System.out.println(
                    "The date is in the future. Please enter a past date."
            );
            return;
        }

        Period difference = Period.between(pastDate, today);

        System.out.println("Time since that date:");

        System.out.println(
                difference.getYears() + " years, " +
                        difference.getMonths() + " months, and " +
                        difference.getDays() + " days"
        );
    }
    public static void countdownToFutureDate() {
        System.out.println("Countdown to a Future Date");
        printDivider();
        LocalDate futureDate = readDate(
                "Enter a future date using MM/dd/yyyy format: "
        );

        if (futureDate == null) {
            return;
        }

        LocalDate today = LocalDate.now();

        if (futureDate.isBefore(today)) {
            System.out.println(
                    "That date is in the past. Please enter a future date."
            );
            return;
        }

        long daysRemaining = ChronoUnit.DAYS.between(
                today, futureDate
        );

        System.out.println(
                "Days until that date: " + daysRemaining
        );
    }

    public static void calculateTimeDuration() {

        System.out.println("Time Duration Calculator");
        printDivider();

        LocalTime startTime = readTime(
                "Enter start time using HH:mm format: "
        );

        if (startTime == null) {
            return;
        }
        LocalTime endTime = readTime(
                "Enter end time using HH:mm format: "
        );

        if (endTime == null) {
            return;
        }
        if (endTime.isBefore(startTime)) {
            System.out.println(
                    "The end time cannot be before the start time."
            );
            System.out.println(
                    "This calculator assumes both times are on the same day."
            );
            return;
        }

        Duration duration = Duration.between(startTime, endTime);

        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();

        System.out.println("Duration:");
        System.out.println(hours + " hours and " + minutes + " minutes");
    }

    public static void convertTimeZones() {

        System.out.println("Time Zone Converter");
        printDivider();

        LocalDate meetingDate = readDate(
                "Enter meeting date using MM/dd/yyyy format: "
        );

        if (meetingDate == null) {
            return;
        }
        LocalTime meetingTime = readTime(
                "Enter meeting time using HH:mm format: "
        );

        if (meetingTime == null) {
            return;
        }
        try {
            ZoneId chicago = ZoneId.of("America/Chicago");

            ZonedDateTime chicagoMeeting = ZonedDateTime.of(
                    meetingDate, meetingTime, chicago
            );
            System.out.println("Meeting Time");
            printDivider();

            displayMeetingTime("Chicago", chicagoMeeting);

            displayMeetingTime(
                    "New York",
                    chicagoMeeting.withZoneSameInstant(
                            ZoneId.of("America/New_York")
                    )
            );

            displayMeetingTime(
                    "Los Angeles",
                    chicagoMeeting.withZoneSameInstant(
                            ZoneId.of("America/Los_Angeles")
                    )
            );

            displayMeetingTime(
                    "London",
                    chicagoMeeting.withZoneSameInstant(
                            ZoneId.of("Europe/London")
                    )
            );
            displayMeetingTime(
                    "Tokyo",
                    chicagoMeeting.withZoneSameInstant(
                            ZoneId.of("Asia/Tokyo")
                    )
            );
        } catch (DateTimeException e) {
            System.out.println(
                    "Unable to convert the meeting time."
            );
        }
    }
    private static void displayMeetingTime(
            String location, ZonedDateTime dateTime) {
        System.out.println(
                location + ": " + dateTime.format(MEETING_FORMAT)
        );
    }
    public static void showInstantTimestamp() {
        Instant currentInstant = Instant.now();
        System.out.println("Current Instant");
        printDivider();
        System.out.println(currentInstant);
        System.out.println();
        System.out.println(
                "An Instant is useful for timestamps, logs, APIs, " +
                        "and databases because it represents a specific " +
                        "moment in time."
        );
    }
    private static LocalDate readDate(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            return LocalDate.parse(input, INPUT_DATE);
        } catch (DateTimeParseException e) {
            System.out.println(
                    "Invalid date format. Please enter the date " +
                            "using MM/dd/yyyy format."
            );
            return null;
        }
    }
    private static LocalTime readTime(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            return LocalTime.parse(input, INPUT_TIME);
        } catch (DateTimeParseException e) {
            System.out.println(
                    "Invalid time format. Please enter the time " +
                            "using HH:mm format."
            );
            return null;
        }
    }
}
