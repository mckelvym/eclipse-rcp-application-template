package template.presenters;

import org.eclipse.ui.IViewPart;

import template.models.IModel;


public interface IPresenter<M extends IModel, V extends IViewPart>
{

	/**
	 * @return the m_Model
	 */
	public abstract M getModel();

	/**
	 * @return the m_View
	 */
	public abstract V getView();

}