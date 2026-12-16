import org.jspecify.annotations.NullMarked;

import ch.scaille.tcwriter.server.config.JsonNullableModule;

@NullMarked 
module ch.scaille.testcase.writer.webapp.backend {

	exports ch.scaille.tcwriter.server.config;
	exports ch.scaille.tcwriter.server.facade;
	exports ch.scaille.tcwriter.server.services;
	exports ch.scaille.tcwriter.server.mappers;
	exports ch.scaille.tcwriter.server.exceptions;
	exports ch.scaille.tcwriter.server.dto;
	exports ch.scaille.tcwriter.server.dao;

	exports ch.scaille.tcwriter.server.webapi.config;
	exports ch.scaille.tcwriter.server.web.controller to spring.web;

	opens ch.scaille.tcwriter.server.config to spring.beans, spring.context, spring.core;
	opens ch.scaille.tcwriter.server.services to spring.core;
	opens ch.scaille.tcwriter.server.mappers to org.mapstruct;

	opens ch.scaille.tcwriter.server.webapi.config to spring.beans, spring.context, spring.core;
	
	requires transitive ch.scaille.testcase.writer.core;
	requires transitive ch.scaille.testcase.writer.javatc.core;
	requires transitive ch.scaille.lib.utils;
	requires transitive ch.scaille.lib.persistence;
	
	requires transitive jakarta.persistence;
	requires transitive jakarta.transaction;
    requires transitive org.slf4j;

	requires transitive tools.jackson.databind;
    
	requires transitive org.apache.tomcat.embed.el;
	
	requires jakarta.servlet;
	requires java.compiler;
	
    requires spring.boot;
	requires spring.boot.webmvc;
	requires spring.boot.autoconfigure;
	
	requires spring.tx;
	requires spring.beans;
	requires spring.context;
	requires spring.aop;
	requires spring.orm;
	requires spring.core;
	requires spring.messaging;
	requires spring.web;
	requires spring.webmvc;
	requires spring.websocket;
	requires spring.security.core;
	requires spring.security.crypto;
	requires spring.security.web;
	requires spring.security.config;
	requires spring.session.core;

    requires org.mapstruct;
	requires org.openapitools.jackson.nullable;
    requires org.junit.platform.commons;

	provides tools.jackson.databind.JacksonModule
			with JsonNullableModule;

}