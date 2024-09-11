package realRole;

import game.GameJFrame;
import realSkill.SkillYiJi;
import role.Role;
import javax.swing.*;

public class RoleGuoJia extends Role {

	public RoleGuoJia(GameJFrame gameJFrame) {
		super("郭嘉", new SkillYiJi(gameJFrame), 4, gameJFrame);
		// TODO Auto-generated constructor stub
	}

	public void paintRole() {
		this.setIcon(new ImageIcon("src/images/P_guojia.jpg"));
	}
}
