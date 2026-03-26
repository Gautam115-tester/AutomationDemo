package com.logger;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Demo {

	public static void main(String[] args) {
		
		Logger log = LogManager.getFormatterLogger();
		log.fatal("This is an fatal message");
		log.error("This is an Error message");
		log.warn("This is an Warn message");
		log.info("This is an Info message");
		log.debug("This is an Debug message");
		log.trace("this is an trace message");
		

	}

}
