package enemies;

import interfaces.EnemyPrototype;
import model.Enemy;

public class DragaoPrototype implements EnemyPrototype {

    private Enemy originalEnemy;

    public DragaoPrototype(int vida, int dano, int velocidade) {
        originalEnemy = new Enemy("Dragao", vida, dano, velocidade);
    }

    @Override
    public Enemy clone() {
        return new Enemy(
                originalEnemy.getName(),
                originalEnemy.getVida(),
                originalEnemy.getDano(),
                originalEnemy.getVelocidade()
        );
    }
}
