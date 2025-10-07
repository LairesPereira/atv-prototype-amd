package enemies;

import interfaces.EnemyPrototype;
import model.Enemy;

public class ZumbiPrototype implements EnemyPrototype {

    private Enemy originalEnemy;

    public ZumbiPrototype(int vida, int dano, int velocidade) {
        originalEnemy = new Enemy("Zumbi", vida, dano, velocidade);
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
