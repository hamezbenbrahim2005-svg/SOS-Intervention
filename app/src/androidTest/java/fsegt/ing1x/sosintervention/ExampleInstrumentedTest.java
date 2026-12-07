package fsegt.ing1x.sosintervention;

import static org.junit.Assert.assertEquals;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

/** Example instrumented test, executed on an Android device. */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {
    @Test
    public void useAppContext() {
        assertEquals(
                "fsegt.ing1x.sosintervention",
                InstrumentationRegistry.getInstrumentation().getTargetContext().getPackageName()
        );
    }
}
