package template;

import org.eclipse.ui.application.IWorkbenchWindowConfigurer;
import org.eclipse.ui.application.WorkbenchAdvisor;
import org.eclipse.ui.application.WorkbenchWindowAdvisor;

import template.constants.IConstants;
import template.managers.Manager;

/**
 * @author mckelvym
 * 
 */
public class ApplicationWorkbenchAdvisor extends WorkbenchAdvisor
{
	@Override
	public void preStartup()
	{
		Manager.getInstance().postStartup();
	}

	@Override
	public void postStartup()
	{
		Manager.getInstance().postStartup();
	}

	@Override
	public boolean preShutdown()
	{
		return Manager.getInstance().preShutdown();
	}

	@Override
	public String getMainPreferencePageId()
	{
		return IConstants.ROOT_PREFERENCE_PAGE_ID;
	}

	@Override
	public WorkbenchWindowAdvisor createWorkbenchWindowAdvisor(
			final IWorkbenchWindowConfigurer p_Configurer)
	{
		return new ApplicationWorkbenchWindowAdvisor(p_Configurer);
	}

	@Override
	public String getInitialWindowPerspectiveId()
	{
		return Perspective.ID;
	}

}
