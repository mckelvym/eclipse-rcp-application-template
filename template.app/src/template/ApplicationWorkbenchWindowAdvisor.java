package template;

import org.eclipse.ui.application.ActionBarAdvisor;
import org.eclipse.ui.application.IActionBarConfigurer;
import org.eclipse.ui.application.IWorkbenchWindowConfigurer;
import org.eclipse.ui.application.WorkbenchWindowAdvisor;

import template.managers.Manager;

/**
 * @author mckelvym
 */
public class ApplicationWorkbenchWindowAdvisor extends WorkbenchWindowAdvisor
{

	public ApplicationWorkbenchWindowAdvisor(
			final IWorkbenchWindowConfigurer p_Configurer)
	{
		super(p_Configurer);
	}

	@Override
	public ActionBarAdvisor createActionBarAdvisor(
			final IActionBarConfigurer p_Configurer)
	{
		return new ApplicationActionBarAdvisor(p_Configurer);
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.ui.application.WorkbenchWindowAdvisor#postWindowOpen()
	 */
	@Override
	public void postWindowOpen()
	{
		/**
		 * Delegate the responsibilities to the manager - it will create the
		 * presenters.
		 */
		Manager.getInstance().postWindowOpen();
	}

	@Override
	public void preWindowOpen()
	{
		/**
		 * Delegate the responsibilities to the manager - it will configure the
		 * window.
		 */
		Manager.getInstance().setWorkbenchWindowConfigurer(
				getWindowConfigurer());
	}

}
