package template;

import org.eclipse.ui.application.IWorkbenchWindowConfigurer;
import org.eclipse.ui.application.WorkbenchAdvisor;
import org.eclipse.ui.application.WorkbenchWindowAdvisor;

/**
 * @author mckelvym
 * 
 */
public class ApplicationWorkbenchAdvisor extends WorkbenchAdvisor
{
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
