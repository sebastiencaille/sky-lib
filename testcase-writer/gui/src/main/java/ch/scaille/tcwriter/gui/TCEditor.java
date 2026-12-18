package ch.scaille.tcwriter.gui;

import static java.util.List.of;

import ch.scaille.util.helpers.ArgsParser;
import javax.swing.SwingUtilities;

import ch.scaille.tcwriter.persistence.testexec.JunitTestExecConfig;

import ch.scaille.tcwriter.gui.frame.TCWriterController;
import ch.scaille.tcwriter.javatc.testexec.JUnitTestExecutor;
import ch.scaille.tcwriter.model.config.TCConfig;
import ch.scaille.tcwriter.persistence.factory.DaoFactory;
import ch.scaille.util.helpers.JavaExt;
import lombok.Builder;

public class TCEditor {

    @Builder
	public static class Args {
		@Builder.Default
		public String configuration = TCConfig.DEFAULT;
	}

	static void main(final String[] args) {
		final var mainArgs = ArgsParser.forBuilder(Args::builder)
                .optionalArgument(of("-c", "--config"), "Name of configuration", 
                        Args.ArgsBuilder::configuration)
                .parse(args)
                .build();

		final var daoConfig = DaoFactory.withFolder(DaoFactory.homeFolder());
		final var configLoader = daoConfig.configDao().setConfiguration(mainArgs.configuration);
		final var modelDao = daoConfig.modelDao();
		
		// TODO: configurable
		final var testJarPath = JavaExt.locationOf(TCEditor.class).resolve("../tc-resources/javatc-resources");
		final var testExecutor = new JUnitTestExecutor(configLoader.getSubConfig(JunitTestExecConfig.class), modelDao,
				testJarPath.resolve("test-client.jar"));
		final var tcWriterController = new TCWriterController(configLoader, modelDao, null, testExecutor);
		SwingUtilities.invokeLater(tcWriterController::start);
	}

}
