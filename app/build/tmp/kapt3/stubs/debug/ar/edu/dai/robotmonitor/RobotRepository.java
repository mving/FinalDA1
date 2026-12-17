package ar.edu.dai.robotmonitor;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lar/edu/dai/robotmonitor/RobotRepository;", "", "client", "Lar/edu/dai/robotmonitor/remote/ApiClient;", "dao", "Lar/edu/dai/robotmonitor/local/RobotDao;", "(Lar/edu/dai/robotmonitor/remote/ApiClient;Lar/edu/dai/robotmonitor/local/RobotDao;)V", "robotsFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Lar/edu/dai/robotmonitor/local/RobotEntity;", "getRobotsFlow", "()Lkotlinx/coroutines/flow/Flow;", "fetchRobots", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOperator", "", "requestOperation", "Lar/edu/dai/robotmonitor/remote/OperationReply;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class RobotRepository {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.ApiClient client = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.local.RobotDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity>> robotsFlow = null;
    
    public RobotRepository(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.remote.ApiClient client, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.local.RobotDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity>> getRobotsFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object fetchRobots(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getOperator(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object requestOperation(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.remote.OperationReply> $completion) {
        return null;
    }
}