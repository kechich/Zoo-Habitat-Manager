package h09;

import h09.abilities.Swims;
import h09.animals.Animal;
import h09.animals.Lion;
import h09.animals.Penguin;
import org.junit.jupiter.api.Test;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * An example JUnit test class.
 */
public class EnclosureTest {

    @Test
    @StudentImplementationRequired("H9.5.1")
    public void testForEach() {
        // TODO: H9.5.1
        Lion l1 = new Lion("1", 10);
        Lion l2 = new Lion("2", 10);
        Lion l3 = new Lion("3", 10);
        assertTrue(l1.isHungry());
        assertTrue(l2.isHungry());
        assertTrue(l3.isHungry());
        GroundEnclosure<Lion> e = new GroundEnclosure<>();
        e.animals.push(l1);
        e.animals.push(l2);
        e.animals.push(l3);
        e.forEach(Animal::eat);
        assertFalse(l1.isHungry());
        assertFalse(l2.isHungry());
        assertFalse(l3.isHungry());


    }


    @Test
    @StudentImplementationRequired("H9.5.2")
    public void testFilter() {
        // TODO: H9.5.2
        Penguin p1 = new Penguin("1", 10, -5);
        Penguin p2 = new Penguin("2", 10, -5);
        WaterEnclosure<Penguin> w = new WaterEnclosure<>();
        w.animals.push(p1);
        w.animals.push(p2);
        p1.swimUp();
        p1.eat();
        p1.swimDown();
        assertFalse(p1.isHungry());
        assertTrue(p2.isHungry());
        assertTrue(p1.getElevation()<Swims.HIGH_ELEVATION);
        assertTrue(p2.getElevation()<Swims.HIGH_ELEVATION);
//        w.filterFunc( WaterEnclosure::new, Animal::isHungry)
//            .filterFunc(WaterEnclosure::new, Enclosure.SWIMS_AT_LOW_ELEVATION)
//            .forEach(Swims::swimUp);
        assertTrue(p1.getElevation()<Swims.HIGH_ELEVATION);
        assertFalse(p2.getElevation()<Swims.HIGH_ELEVATION);

//        w.filterFunc( WaterEnclosure::new, Animal::isHungry).forEach(Enclosure.EAT_AND_SINK());
        assertFalse(p2.isHungry());
        assertFalse(p1.isHungry());
        assertTrue(p1.getElevation()<Swims.HIGH_ELEVATION);
        assertTrue(p2.getElevation()<Swims.HIGH_ELEVATION);
    }
}
