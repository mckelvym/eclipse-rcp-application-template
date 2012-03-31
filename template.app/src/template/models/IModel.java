/**
 * 
 */
package template.models;

import template.util.IPropertyChangeListenable;

/**
 * Generic model interface.
 * 
 * @author mckelvym
 * 
 */
public interface IModel extends IPropertyChangeListenable
{
	/**
	 * 
	 * @return the name of the model.
	 */
	public String getModelName();

	/**
	 * Performs model validation and returns true if no exceptions were thrown.
	 * 
	 * @return True if the model is valid.
	 */
	public Boolean isValid();

	/**
	 * Perform model validation, if any.
	 * 
	 * @throws Exception
	 *             The reason validation failed.
	 */
	public void validateModel() throws Exception;
}
