package frc.robot;


public class RobotMode {
    public enum Mode {
        IDLE,
        INTAKE,
        SHOOT,
        COLLECT_AND_SHOOT
    }

    private static Mode currentMode = Mode.IDLE;

    public static void setCurrentMode(Mode mode) {
        currentMode = mode;
    }

    public static Mode getCurrentMode() {
        return currentMode;
    }

    public void SetToIdle() {
        if (currentMode != Mode.INTAKE && currentMode != Mode.SHOOT && currentMode != Mode. COLLECT_AND_SHOOT) {
            RobotMode.setCurrentMode(Mode.IDLE);
        }
    }
    
    }

