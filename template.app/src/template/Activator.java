package template;

import static template.constants.IConstants.LOG_FILE_PATH;

import java.net.URL;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.Path;
import org.eclipse.core.runtime.Platform;
import org.eclipse.jface.resource.ImageDescriptor;
import org.eclipse.jface.viewers.deferred.IConcurrentModel;
import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;

import template.constants.IConstants;

/**
 * The activator class controls the plug-in life cycle
 * 
 * @author mckelvym
 */
public class Activator extends AbstractUIPlugin
{
	/**
	 * This is kept because it might be "expected" to be here...(by other
	 * programmers)
	 */
	public static final String	PLUGIN_ID	= IConstants.PLUGIN_ID;

	// The shared instance
	private static Activator	plugin;

	/**
	 * Returns the shared instance
	 * 
	 * @return the shared instance
	 */
	public static Activator getDefault()
	{
		return plugin;
	}

	/**
	 * Returns an image descriptor for the image file at the given plug-in
	 * relative path
	 * 
	 * @param p_Path
	 *            the path
	 * @return the image descriptor
	 */
	public static ImageDescriptor getImageDescriptor(final String p_Path)
	{
		return imageDescriptorFromPlugin(PLUGIN_ID, p_Path);
	}

	/**
	 * The constructor
	 */
	public Activator()
	{
		/**
		 * Get the path to the log4j properties file.
		 */
		final Bundle bundle = Platform.getBundle(Activator.PLUGIN_ID);
		final URL url = FileLocator.find(bundle, new Path(LOG_FILE_PATH), null);
		if (url != null)
		{
			PropertyConfigurator.configure(url);
			Logger.getRootLogger().info(
					"Starting with custom log4j properties.");
		}
		else
		{
			BasicConfigurator.configure();
			Logger.getRootLogger()
					.info("Starting with basic log4j properties.");
		}

	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.ui.plugin.AbstractUIPlugin#start(org.osgi.framework.BundleContext
	 * )
	 */
	@Override
	public void start(final BundleContext p_Context) throws Exception
	{
		super.start(p_Context);
		plugin = this;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.ui.plugin.AbstractUIPlugin#stop(org.osgi.framework.BundleContext
	 * )
	 */
	@Override
	public void stop(final BundleContext p_Context) throws Exception
	{
		plugin = null;
		super.stop(p_Context);
	}
}
