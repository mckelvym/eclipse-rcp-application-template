/**
 * 
 */
package template.constants;

import org.eclipse.core.runtime.Platform;

/**
 * @author mckelvym
 * 
 */
public interface IConstants
{
	public static final String	PLUGIN_ID				= "template.app";
	public static final String	VERSION_NUMBER			= "1.0";

	/**
	 * Relative to plugin root.
	 */
	public static final String	LOG_FILE_PATH			= "/log4j.properties";

	public static final String	OS						= Platform.getOS();
	/**
	 * Is current os Windows?
	 */
	public static final Boolean	IS_OS_WIN				= OS.equals(Platform.OS_WIN32);
	/**
	 * Is current os "Mac OS X"?
	 */
	public static final Boolean	IS_OS_MAC				= OS.equals(Platform.OS_MACOSX);
	/**
	 * Is current os "Linux"?
	 */
	public static final Boolean	IS_OS_LINUX				= OS.equals(Platform.OS_LINUX);

	/**
	 * Preference page id of the main template preferences.
	 */
	public static final String	ROOT_PREFERENCE_PAGE_ID	= PLUGIN_ID
																+ ".rootPreferencePage";

	public static final String	TIMEZONE				= "UTC";

}
