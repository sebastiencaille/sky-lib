package ch.scaille.tcwriter.examples.websearch.selectors;

import ch.scaille.tcwriter.annotations.TCApi;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@TCApi(description = "how to execute the search", humanReadable = "", isSelector = true)
public record EngineSearchSelector(String queryUrl, String mainPageXPath, String linkXPath) {

    @TCApi(description = "Wikipedia search", humanReadable = "on Wikipedia", isSelector = true)
    public static EngineSearchSelector wikipedia(String query) {
        return new EngineSearchSelector(
        		"https://en.wikipedia.org/wiki/" + URLEncoder.encode(query, StandardCharsets.UTF_8),
        		"//main[//span/text()='" + query + "']//div[@id='bodyContent']",
        		".//a[%s(@title, '%s')]");
    }

    @TCApi(description = "Bing search", humanReadable = "on Bing", isSelector = true)
    public static EngineSearchSelector bing(String query) {
        return new EngineSearchSelector(
        		"https://www.bing.com/search?q=" + URLEncoder.encode(query, StandardCharsets.UTF_8), 
        		"//div[@id='b_content']",
        		".//h2/a[%s(@text, '%s')]");
    }
    
    @TCApi(description = "Other search engine, search query will be appended to the url", humanReadable = "on %s", isSelector = true)
    public static EngineSearchSelector other(String url) {
        return new EngineSearchSelector(url, "//", "//*[%s(@text, '%s']");
    }
}
