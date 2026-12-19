package lunartools.sqlrepeatabler.core.ui.action;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JFileChooser;
import javax.swing.JFrame;

import lunartools.SwingTools;
import lunartools.sqlrepeatabler.common.util.Dialogs;
import lunartools.sqlrepeatabler.common.util.SqlFileFilter;
import lunartools.sqlrepeatabler.core.SqlRepeatablerModel;
import lunartools.sqlrepeatabler.core.controller.FileController;
import lunartools.sqlrepeatabler.infrastructure.config.SaveFolderOption;
import lunartools.sqlrepeatabler.infrastructure.config.Settings;

class SaveAsAction extends AbstractAction {
	private SqlRepeatablerModel model;
	private final FileController fileController;
	private final JFrame parentFrame;

	public SaveAsAction(SqlRepeatablerModel model, FileController fileController, JFrame parentFrame) {
		super("Save As");
		this.model = model;
		this.fileController=fileController;
		this.parentFrame=parentFrame;

		putValue(SHORT_DESCRIPTION, "Save converted scripts");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		final JFileChooser fileChooser= new JFileChooser() {
			public void updateUI() {
				putClientProperty("FileChooser.useShellFolder", Boolean.FALSE);
				super.updateUI();
			}
		};
		fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
		fileChooser.setAcceptAllFileFilterUsed(false);
		fileChooser.addChoosableFileFilter(new SqlFileFilter());
		File file=null;

		SaveFolderOption saveFolderOption=Settings.getInstance().getSaveFolderOption();
		if(saveFolderOption==SaveFolderOption.LAST_OPEN) {
			ArrayList<File> inputFiles=model.getSqlInputFiles();
			if(inputFiles.size()>0) {
				file=inputFiles.get(0).getParentFile();
				fileChooser.setCurrentDirectory(file.getAbsoluteFile());
			}
		}else if(saveFolderOption==SaveFolderOption.LAST_SAVE) {
			String folder=Settings.getInstance().getString(Settings.FILE_SAVEFOLDER);
			if(folder!=null) {
				file=new File(folder);
				fileChooser.setCurrentDirectory(file);
			}
		}

		fileChooser.setDialogTitle("Select file to save");
		fileChooser.setPreferredSize(new Dimension(800,(int)(800/SwingTools.SECTIOAUREA)));
		if(fileChooser.showSaveDialog(parentFrame)==JFileChooser.APPROVE_OPTION) {
			file=fileChooser.getSelectedFile();
			String filename=file.getName();
			if(!filename.toLowerCase().endsWith(SqlFileFilter.FILEEXTENSION)) {
				file=new File(file.getParentFile(),filename+SqlFileFilter.FILEEXTENSION);
			}
			if(file.exists() && Dialogs.userCanceledFileExistsDialogue(String.format("File already exists, OK to overwrite?\n%s", file.getAbsolutePath()),parentFrame)) {
				return;
			}
			Settings.getInstance().setString(Settings.FILE_SAVEFOLDER, file.getParent());
			fileController.saveFile(file);
		}
	}

}
