/**
 * 
 */
package template.models.impl;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import template.models.IModel;

import com.google.common.base.Objects;

/**
 * @author mckelvym
 * 
 */
public abstract class AbstractModel implements IModel
{
	protected PropertyChangeSupport	m_PropertyListeners;

	/**
	 * 
	 */
	public AbstractModel()
	{
		m_PropertyListeners = new PropertyChangeSupport(this);
	}

	@Override
	public void addPropertyChangeListener(final PropertyChangeListener listener)
	{
		m_PropertyListeners.addPropertyChangeListener(listener);
	}

	@Override
	public void firePropertyChange(final String propertyName,
			final Object oldValue, final Object newValue)
	{
		m_PropertyListeners
				.firePropertyChange(propertyName, oldValue, newValue);
	}

	@Override
	public String getModelName()
	{
		return Objects.toStringHelper(this).toString();
	}

	@Override
	public PropertyChangeListener[] getPropertyChangeListeners()
	{
		return m_PropertyListeners.getPropertyChangeListeners();
	}

	@Override
	public boolean hasListeners()
	{
		return getPropertyChangeListeners().length > 0;
	}

	@Override
	public void removePropertyChangeListener(
			final PropertyChangeListener listener)
	{
		m_PropertyListeners.removePropertyChangeListener(listener);
	}

	@Override
	public Boolean isValid()
	{
		try
		{
			validateModel();
		}
		catch (final Exception e)
		{
			return false;
		}

		return true;
	}

}
