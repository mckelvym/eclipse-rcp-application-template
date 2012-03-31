/**
 * 
 */
package template.presenters;

import java.util.concurrent.Callable;

import template.models.IModel;
import template.views.ITemplateView;


/**
 * @author mckelvym
 * 
 */
public class TemplatePresenter extends
		AbstractPresenter<IModel, ITemplateView>
{
	public TemplatePresenter(final Callable<IModel> p_ModelCallable,
			final Callable<ITemplateView> p_ViewCallable) throws Exception
	{
		super(p_ModelCallable, p_ViewCallable);
	}
}
