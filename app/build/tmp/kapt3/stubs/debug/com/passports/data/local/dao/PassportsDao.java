package com.passports.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0018\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u0012"}, d2 = {"Lcom/passports/data/local/dao/PassportsDao;", "", "getAllPins", "", "Lcom/passports/data/local/entity/PinEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllPlaces", "Lcom/passports/data/local/entity/PlaceEntity;", "getLockedPlaces", "getPlaceById", "placeId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPin", "", "pin", "(Lcom/passports/data/local/entity/PinEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unlockPlace", "app_debug"})
@androidx.room.Dao()
public abstract interface PassportsDao {
    
    @androidx.room.Query(value = "SELECT * FROM Places")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllPlaces(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.passports.data.local.entity.PlaceEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM Places WHERE isUnlocked = 0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLockedPlaces(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.passports.data.local.entity.PlaceEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM Places WHERE id = :placeId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPlaceById(@org.jetbrains.annotations.NotNull()
    java.lang.String placeId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.passports.data.local.entity.PlaceEntity> $completion);
    
    @androidx.room.Query(value = "UPDATE Places SET isUnlocked = 1 WHERE id = :placeId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object unlockPlace(@org.jetbrains.annotations.NotNull()
    java.lang.String placeId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertPin(@org.jetbrains.annotations.NotNull()
    com.passports.data.local.entity.PinEntity pin, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM Pins")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllPins(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.passports.data.local.entity.PinEntity>> $completion);
}