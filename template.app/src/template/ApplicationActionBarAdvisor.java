package template;

import org.eclipse.core.runtime.Platform;
import org.eclipse.jface.action.ICoolBarManager;
import org.eclipse.jface.action.IMenuManager;
import org.eclipse.ui.actions.ActionFactory.IWorkbenchAction;
import org.eclipse.ui.application.ActionBarAdvisor;
import org.eclipse.ui.application.IActionBarConfigurer;

/**
 * An action bar advisor is responsible for creating, adding, and disposing of
 * the actions added to a workbench window. Each window will be populated with
 * new actions.
 * 
 * @author mckelvym
 */
public class ApplicationActionBarAdvisor extends ActionBarAdvisor
{

	private IWorkbenchAction	preferencesAction;
	private IWorkbenchAction	aboutAction;
	private IWorkbenchAction	helpSearchAction;
	private IWorkbenchAction	helpAction;
//	private ICoolBarManager		m_CoolBar;

	public ApplicationActionBarAdvisor(final IActionBarConfigurer p_Configurer)
	{
		super(p_Configurer);
	}

	@Override
	protected void fillCoolBar(final ICoolBarManager p_CoolBar)
	{
		// m_CoolBar = p_CoolBar;
		// m_CoolBar.add();
	}

	// @Override
	// protected void fillMenuBar(final IMenuManager p_MenuBar)
	// {
	// final MenuManager toolsMenu = new MenuManager("&Tools",
	// "template.toolsMenu");
	//
	// if (template.constants.IConstants.IS_OS_MAC)
	// {
	// toolsMenu.add(preferencesAction);
	// }
	//
	// p_MenuBar.add(toolsMenu);
	//
	// final MenuManager helpMenu = new MenuManager("&Help",
	// IWorkbenchActionConstants.M_HELP);
	//
	// helpMenu.add(helpSearchAction);
	// helpMenu.add(helpAction);
	// helpMenu.add(aboutAction);
	//
	// p_MenuBar.add(helpMenu);
	// }
	//
	// public IToolBarManager getAnimationToolBar()
	// {
	// return m_AnimationToolbar;
	// }
	//
	// public ICoolBarManager getCoolBarManager()
	// {
	// return m_CoolBar;
	// }
	//
	// public IToolBarManager getGlobeSectionsToolBar()
	// {
	// return m_GlobeSectionsToolbar;
	// }
	//
	// public IAction[] getMultiGlobePerspectiveActions()
	// {
	// return m_MultiGlobePerspectiveAction;
	// }
	//
	// public IAction getNewGlobeSectionAction()
	// {
	// return m_NewGlobeAction;
	// }
	//
	// @Override
	// protected void makeActions(final IWorkbenchWindow p_Window)
	// {
	// m_NewGlobeAction = new NewGlobeSectionAction();
	// for (int i = 0; i < m_MultiGlobePerspectiveAction.length; i++)
	// {
	// m_MultiGlobePerspectiveAction[i] = new MultiGlobePerspectiveAction(
	// i);
	// }
	//
	// m_AnimationActions = AnimationControlsContainer.getInstance();
	// preferencesAction = ActionFactory.PREFERENCES.create(p_Window);
	// helpSearchAction = ActionFactory.HELP_SEARCH.create(p_Window);
	// helpAction = ActionFactory.HELP_CONTENTS.create(p_Window);
	// aboutAction = ActionFactory.ABOUT.create(p_Window);
	// register(preferencesAction);
	// register(helpSearchAction);
	// register(helpAction);
	// register(aboutAction);
	// register(m_NewGlobeAction);
	// for (final Action a : m_MultiGlobePerspectiveAction)
	// {
	// register(a);
	// }
	// for (final Action a : m_AnimationActions.getActions())
	// {
	// register(a);
	// }
	//
	// this.setupAnimationTools();
	// }

}
