/**
 * 
 */
package template.presenters;

import java.util.concurrent.Callable;

import template.models.IModel;
import template.views.IFileRenameView;


/**
 * @author mckelvym
 * 
 */
public class FileRenamePresenter extends
		AbstractPresenter<IModel, IFileRenameView>
{
	public FileRenamePresenter(final Callable<IModel> p_ModelCallable,
			final Callable<IFileRenameView> p_ViewCallable) throws Exception
	{
		super(p_ModelCallable, p_ViewCallable);
	}
}
