/**
 * 
 */
package template.preferences;

import java.io.File;

import org.eclipse.jface.preference.IPreferenceStore;
import org.eclipse.ui.PlatformUI;

/**
 * @author mckelvym
 * 
 */
public class Prefs implements IPrefs
{
	public static IPreferenceStore getStore()
	{
		return PlatformUI.getPreferenceStore();
	}

	/**
	 * Marshal the strings of file paths for storing in preferences.
	 * 
	 * @param p_FilePaths
	 * @return
	 */
	public static String marshalFilePaths(final String[] p_FilePaths)
	{
		String s = "";
		for (final String path : p_FilePaths)
		{
			if (!s.equals(""))
			{
				s += File.pathSeparator;
			}
			s += path;
		}
		return s;
	}

	/**
	 * Setup the default values in the preference store.
	 */
	public static void setupDefaults()
	{
		// final IPreferenceStore store = getStore();

		// store.setDefault(GLOBE_INDICATOR_SIZE_ID,
		// GLOBE_INDICATOR_SIZE_DEFAULTVALUE);
	}

	/**
	 * Unmarshal the strings of file paths.
	 * 
	 * @param p_FilePathsMarshalled
	 * @return
	 */
	public static String[] unmarshalFilePaths(final String p_FilePathsMarshalled)
	{
		return p_FilePathsMarshalled.split(File.pathSeparator);
	}
}
