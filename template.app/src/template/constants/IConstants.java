/**
 * 
 */
package template.constants;

/**
 * @author mckelvym
 * 
 */
public interface IConstants
{
	public static final String		PLUGIN_ID						= "template.app";
	public static final String		VERSION_NUMBER					= "1.0";

	/**
	 * Relative to plugin root.
	 */
	public static final String		LOG_FILE_PATH					= "/log4j.properties";

	/**
	 * Is current os "Mac OS X"?
	 */
	public static final Boolean		IS_OS_MAC						= System.getProperty(
																			"os.name")
																			.equals("Mac OS X") ? true
																			: false;
	/**
	 * Is current os "Linux"?
	 */
	public static final Boolean		IS_OS_LINUX						= System.getProperty(
																			"os.name")
																			.equals("Linux") ? true
																			: false;
	
	/**
	 * Preference page id of the main template preferences.
	 */
	public static final String PREFERENCE_PAGE_ID = "template.app.mainPreferencePage";
	/**
	 * Html page that has preference help.
	 */
	public static final String PREFERENCE_HELP_PAGE_ID = "/template.app.help/html/preferences.html";
	

	public static final String		FILE_PATH_SAVE_PROMPT_TEXT		= "Select a Folder to Save the Output";
	public static final String		FILE_PATH_SAVE_PROMPT_TITLE		= "Choose Output Directory";
	public static final String		FILE_PATH_OPEN_PROMPT_TEXT		= "Select an Input Folder";
	public static final String		FILE_PATH_OPEN_PROMPT_TITLE		= "Choose Input Directory";

}
