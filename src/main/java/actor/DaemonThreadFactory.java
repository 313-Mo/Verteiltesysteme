package actor;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.Executors;

public class DaemonThreadFactory implements ThreadFactory {

    @Override
    public Thread newThread(Runnable runnableTask) {
        Thread thread = Executors.defaultThreadFactory().newThread(runnableTask);
        thread.setDaemon(true);
        return thread;
    }
}

