package realRole;

import javax.swing.ImageIcon;

import game.GameJFrame;
import realSkill.SkillKuRou;
import role.Role;

public class RoleHuangGai extends Role {

	final boolean sendShaFlag = true;

	public RoleHuangGai(GameJFrame gameJFrame) {
		super("黄盖", new SkillKuRou(gameJFrame), 4, gameJFrame);
	}

	public void paintRole() {
		this.setIcon(new ImageIcon("src/images/P_huanggai.jpg"));
	}

}
