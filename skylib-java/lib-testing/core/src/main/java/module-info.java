import org.jspecify.annotations.NullMarked;

import ch.scaille.testing.api.TestBootstrapService;

@NullMarked
module ch.scaille.lib.testing.core {

    exports ch.scaille.testing.api;
	
    requires transitive org.jspecify;
    
    requires java.logging;
    
    requires spring.core;
	requires spring.context;
	requires spring.beans;
	requires spring.boot.autoconfigure;
	requires static lombok;

    uses TestBootstrapService;

}