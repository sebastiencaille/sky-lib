package ch.scaille.tcwriter.bpmn.flowable.test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

import ch.scaille.tcwriter.bpmn.flowable.FlowableGenerator;
import org.apache.velocity.app.VelocityEngine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.scaille.tcwriter.examples.ExampleFactory;

class FlowableGenerationTest {
    
    @Test
    void testGeneration() throws IOException {
        final var helper = new ExampleFactory();
        final var dictionary = helper.generateDictionary();

        final var outputFolder = Paths.get("./target/flowableModel");
        new FlowableGenerator(dictionary, outputFolder) {
            @Override
            public VelocityEngine generate() throws IOException {
                final var engine = super.generate();
                generateFile(engine, Map.of(), "../flowable_oss_test/TCW-TEST.bpmn", "TCW-TEST.bpmn");
                return engine;
            }
        }.generate();
        try (var fileList = Files.list(outputFolder)) {
            Assertions.assertEquals(26, fileList.count());
        }
    }
    
}
