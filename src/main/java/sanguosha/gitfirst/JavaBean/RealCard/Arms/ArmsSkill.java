package sanguosha.gitfirst.JavaBean.RealCard.Arms;

public class ArmsSkill {
    public static void PutOn(int ID){
        //函数体
        switch(ID){

            case 1:
                //函数体 play.maxsha=Integer.MAX_VALUE;
                break;

            case 2:
                //函数体
                break;
        }
    }

    public static void PutDown(int ID){
        //函数体
        switch(ID){

            case 1:
                //函数体play.maxsha=1;
                break;

            case 2:
                //函数体
                break;
        }
    }

    public static void Activate(int ID){
        //函数体
        switch(ID){

            case 1:
                //空
                break;

            case 2:
                //函数体
                //if(Sha.use(player player,player target)){
                // 直接调用闪响应 也就是直接改变状态为将要掉血
                // }
                //无视防具
                break;

            case 3:
                //函数体
                //
                //if(target.state=0){bool sha.state=false};
                //杀被闪响应可继续出杀，直到未响应
                break;

            case 4:
                //函数体
                //if(调用将受伤函数){
                //调用两次弃牌函数
                //discardcard()*2
                // }
                //如果出杀未被响应，则可选择弃置对方两张牌
                //跳过掉血程序
                break;

            case 6:
                //函数体
                //出牌函数*2
                //sha.use(player,target);
            case 7:
                //函数体
                //if(state=0)
                //出牌函数*2
                //state=2(造成伤害)
        }
    }
}
