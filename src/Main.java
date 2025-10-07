import enemies.DragaoPrototype;
import enemies.ZumbiPrototype;
import interfaces.EnemyPrototype;
import model.Enemy;


public class Main {
    public static void main(String[] args) {
        EnemyPrototype firstEnemy = new ZumbiPrototype(10, 3, 2);
        EnemyPrototype secondEnemy  = new DragaoPrototype(100, 350, 80);

        Enemy zumbi = firstEnemy.clone();
        Enemy dragao = secondEnemy.clone();

        zumbi.setVelocidade(15);
        dragao.setVelocidade(150);

        zumbi.exibirInfo();
        dragao.exibirInfo();
    }
}
