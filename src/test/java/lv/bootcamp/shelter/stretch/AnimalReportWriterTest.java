package lv.bootcamp.shelter.stretch;

import lv.bootcamp.shelter.model.Animal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
/**
 * Stretch goal: Testing file output
 *
 * Practice:
 * - Writing to temp files and reading them back
 * - String content assertions
 * - Cleanup with Files.deleteIfExists
 *
 * Instructions:
 * These tests verify that AnimalReportWriter produces correct output.
 * This task is optional — attempt it after completing tasks 1–6.
 */
@DisplayName("AnimalReportWriter (stretch)")
class AnimalReportWriterTest {

    private final AnimalReportWriter writer = new AnimalReportWriter();

    @Test
    @DisplayName("writes report file that contains total count")
    void shouldWriteTotalCount() throws IOException {
        Animal buddy = new Animal("Buddy", "Dog", 3, true, LocalDate.now());
        Animal luna = new Animal("Luna", "Cat", 2, true, LocalDate.now());
        Animal max = new Animal("Max", "Dog", 5, false, LocalDate.now());
        List<Animal> animals = List.of(buddy, luna, max);

        Path output = Files.createTempFile("report-test", ".txt");

        try {
            writer.writeReport(animals, output);
            String content = Files.readString(output, StandardCharsets.UTF_8);

            assertThat(content).contains("Total animals: 3");
        } finally {
            Files.deleteIfExists(output);
        }
    }

    @Test
    @DisplayName("writes per-species breakdown in alphabetical order")
    void shouldWriteSpeciesBreakdown() throws IOException {
        Animal buddy = new Animal("Buddy", "Dog", 3, true, LocalDate.now());
        Animal luna = new Animal("Luna", "Cat", 2, true, LocalDate.now());
        Animal bella = new Animal("Bella", "Cat", 1, false, LocalDate.now());
        List<Animal> animals = List.of(buddy, luna, bella);

        Path output = Files.createTempFile("report-test-breakdown", ".txt");

        try {
            writer.writeReport(animals, output);
            String content = Files.readString(output, StandardCharsets.UTF_8);

            assertThat(content).containsSubsequence("Cat", "Dog");

            assertThat(content).contains("Cat");
            assertThat(content).contains("Dog");
        } finally {
            Files.deleteIfExists(output);
        }
    }

    @Test
    @DisplayName("writes oldest animal per species")
    void shouldWriteOldestPerSpecies() throws IOException {
        Animal buddy = new Animal("Buddy", "Dog", 3, true, LocalDate.now());
        Animal max = new Animal("Max", "Dog", 5, false, LocalDate.now());
        Animal luna = new Animal("Luna", "Cat", 2, true, LocalDate.now());
        List<Animal> animals = List.of(buddy, max, luna);

        Path output = Files.createTempFile("report-test-oldest", ".txt");

        try {
            writer.writeReport(animals, output);
            String content = Files.readString(output, StandardCharsets.UTF_8);

            assertThat(content).contains("Max").contains("5");
            assertThat(content).contains("Luna").contains("2");
        } finally {
            Files.deleteIfExists(output);
        }
    }
}
