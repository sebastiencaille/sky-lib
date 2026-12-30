package ch.scaille.tcwriter.examples.websearch.dto;

import java.util.function.Function;

import ch.scaille.tcwriter.annotations.TCApi;

@TCApi(description = "how to execute the search", humanReadable = "", isSelector = true)
public record MatcherDto(Function<String, String> matcher) {

    @TCApi(description = "First link that starts with...", humanReadable = "the first link that starts with %s")
    public static MatcherDto startsWith(String start) {
        return new MatcherDto(link -> link.formatted("starts-with", start));
    }

    @TCApi(description = "First link that contains...", humanReadable = "the first link that contains %s")
    public static MatcherDto contains(String contains) {
    	return new MatcherDto(link -> link.formatted("contains", contains));
    }
}
