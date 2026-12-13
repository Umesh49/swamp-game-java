package JunitTest;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    SaveLoadTest.class,
    GameTest.class,
    GUITest.class,
    
})
public class AllTestRun {
}
