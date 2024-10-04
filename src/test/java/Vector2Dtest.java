import fr.univamu.svg.Vector2D;
import org.junit.jupiter.api.Test;

public class Vector2Dtest {
    @Test
    void add() {
        Vector2D ZERO = new Vector2D(0, 0);

        Vector2D ONE = new Vector2D(1, 1);
        asserThat(ZERO.add(ONE)).isEqualTo(ONE);


    }
}
