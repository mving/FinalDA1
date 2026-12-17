package ar.edu.dai.robotmonitor;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e\u00a8\u0006\u000f"}, d2 = {"Lar/edu/dai/robotmonitor/SyncState;", "", "()V", "EmptyConfirmed", "ErrorNoData", "ErrorWithData", "Initial", "Loading", "SuccessWithData", "Lar/edu/dai/robotmonitor/SyncState$EmptyConfirmed;", "Lar/edu/dai/robotmonitor/SyncState$ErrorNoData;", "Lar/edu/dai/robotmonitor/SyncState$ErrorWithData;", "Lar/edu/dai/robotmonitor/SyncState$Initial;", "Lar/edu/dai/robotmonitor/SyncState$Loading;", "Lar/edu/dai/robotmonitor/SyncState$SuccessWithData;", "app_debug"})
public abstract class SyncState {
    
    private SyncState() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lar/edu/dai/robotmonitor/SyncState$EmptyConfirmed;", "Lar/edu/dai/robotmonitor/SyncState;", "()V", "app_debug"})
    public static final class EmptyConfirmed extends ar.edu.dai.robotmonitor.SyncState {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.SyncState.EmptyConfirmed INSTANCE = null;
        
        private EmptyConfirmed() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lar/edu/dai/robotmonitor/SyncState$ErrorNoData;", "Lar/edu/dai/robotmonitor/SyncState;", "()V", "app_debug"})
    public static final class ErrorNoData extends ar.edu.dai.robotmonitor.SyncState {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.SyncState.ErrorNoData INSTANCE = null;
        
        private ErrorNoData() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lar/edu/dai/robotmonitor/SyncState$ErrorWithData;", "Lar/edu/dai/robotmonitor/SyncState;", "()V", "app_debug"})
    public static final class ErrorWithData extends ar.edu.dai.robotmonitor.SyncState {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.SyncState.ErrorWithData INSTANCE = null;
        
        private ErrorWithData() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lar/edu/dai/robotmonitor/SyncState$Initial;", "Lar/edu/dai/robotmonitor/SyncState;", "()V", "app_debug"})
    public static final class Initial extends ar.edu.dai.robotmonitor.SyncState {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.SyncState.Initial INSTANCE = null;
        
        private Initial() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lar/edu/dai/robotmonitor/SyncState$Loading;", "Lar/edu/dai/robotmonitor/SyncState;", "()V", "app_debug"})
    public static final class Loading extends ar.edu.dai.robotmonitor.SyncState {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.SyncState.Loading INSTANCE = null;
        
        private Loading() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lar/edu/dai/robotmonitor/SyncState$SuccessWithData;", "Lar/edu/dai/robotmonitor/SyncState;", "()V", "app_debug"})
    public static final class SuccessWithData extends ar.edu.dai.robotmonitor.SyncState {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.SyncState.SuccessWithData INSTANCE = null;
        
        private SuccessWithData() {
        }
    }
}