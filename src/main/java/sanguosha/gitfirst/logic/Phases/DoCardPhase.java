package sanguosha.gitfirst.logic.Phases;

import sanguosha.gitfirst.logic.Sanguosha.Player;

public class DoCardPhase extends Phase{
    @Override

    public void PhaseStart(Player tmp) {
        super.PhaseStart(tmp);
        if(tmp.isCanDo())
        {
            int  operation;
            operation=tmp.getOperationID();
            while(operation!=0)
            {
                switch (operation)
                {
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    default:
                        System.out.println("UnExcepted Operation!");
                        break;
                }
                operation = tmp.getOperationID();
            }
        }
    }
}
