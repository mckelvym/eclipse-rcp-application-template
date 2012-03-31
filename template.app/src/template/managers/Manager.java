/**
 * 
 */
package template.managers;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.common.base.Preconditions.checkState;

import java.util.concurrent.Callable;

import org.apache.log4j.Logger;
import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.application.IWorkbenchWindowConfigurer;

import template.models.IModel;
import template.models.impl.TemplateModel;
import template.presenters.TemplatePresenter;
import template.presenters.IPresenter;
import template.views.ITemplateView;
import template.views.IView;
import template.views.impl.TemplateView;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.ImmutableMultiset;

/**
 * @author mckelvym
 * 
 */
public class Manager
{
	private static class Holder
	{
		private static final Manager	INSTANCE	= new Manager();
	}

	private static final Logger	log	= Logger.getLogger(Manager.class);

	public static Manager getInstance()
	{
		return Holder.INSTANCE;
	}

	private IWorkbenchWindowConfigurer									m_WorkbenchWindowConfigurer;

	private IWorkbenchWindow											m_WorkbenchWindow;

	private HashMultiset<IPresenter<? extends IModel, ? extends IView>>	m_Presenters;

	private Manager()
	{
		m_Presenters = HashMultiset.create();
	}

	/**
	 * @return the m_Presenters
	 */
	public ImmutableMultiset<IPresenter<? extends IModel, ? extends IView>> getPresenters()
	{
		return ImmutableMultiset.copyOf(m_Presenters);
	}

	/**
	 * @return the m_WorkbenchWindow
	 */
	public IWorkbenchWindow getWorkbenchWindow()
	{
		return m_WorkbenchWindow;
	}

	private IPresenter<? extends IModel, ? extends IView> internalInitTemplatePresenter()
			throws Exception
	{
		return new TemplatePresenter(new Callable<IModel>()
		{

			@Override
			public IModel call() throws Exception
			{
				return new TemplateModel();
			}
		}, new Callable<ITemplateView>()
		{

			@Override
			public ITemplateView call() throws Exception
			{

				return (ITemplateView) m_WorkbenchWindow.getActivePage()
						.showView(TemplateView.ID);
			}
		});
	}

	private void internalInitMVP()
	{
		try
		{
			m_Presenters.add(internalInitTemplatePresenter());
		}
		catch (final Exception e)
		{
			log.error("Unable to create view(s).", e);
			final MessageBox mb = new MessageBox(m_WorkbenchWindow.getShell(),
					SWT.ICON_ERROR | SWT.OK);
			mb.setText("Error");
			mb.setMessage("Unable to create view(s).");
			mb.open();
		}
	}

	private void internalInitWorkbenchWindowConfigurer()
	{
		checkNotNull(m_WorkbenchWindowConfigurer);
		m_WorkbenchWindowConfigurer.setInitialSize(new Point(400, 300));
		m_WorkbenchWindowConfigurer.setShowCoolBar(false);
		m_WorkbenchWindowConfigurer.setShowStatusLine(false);
		m_WorkbenchWindow = m_WorkbenchWindowConfigurer.getWindow();
	}

	public void preStartup()
	{
	}

	public void postStartup()
	{
	}

	/**
	 * 
	 * @return <code>true</code> to allow the workbench to proceed with
	 *         shutdown, <code>false</code> to veto a non-forced shutdown
	 */
	public boolean preShutdown()
	{
		return true;
	}

	public void postWindowOpen()
	{
		checkState(m_WorkbenchWindowConfigurer != null);
		internalInitMVP();
	}

	public void setWorkbenchWindowConfigurer(
			final IWorkbenchWindowConfigurer p_WorkbenchWindowConfigurer)
	{
		checkArgument(p_WorkbenchWindowConfigurer != null);
		checkState(m_WorkbenchWindowConfigurer == null);
		m_WorkbenchWindowConfigurer = p_WorkbenchWindowConfigurer;
		internalInitWorkbenchWindowConfigurer();
	}
}