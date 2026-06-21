package com.passports.domain.usecase;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0086B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0012"}, d2 = {"Lcom/passports/domain/usecase/ValidateGeofenceUseCase;", "", "dao", "Lcom/passports/data/local/dao/PassportsDao;", "(Lcom/passports/data/local/dao/PassportsDao;)V", "calculateDistance", "", "lat1", "lon1", "lat2", "lon2", "invoke", "Lkotlin/Result;", "Lcom/passports/data/local/entity/PlaceEntity;", "currentLat", "currentLon", "invoke-0E7RQCE", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ValidateGeofenceUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.passports.data.local.dao.PassportsDao dao = null;
    
    @javax.inject.Inject()
    public ValidateGeofenceUseCase(@org.jetbrains.annotations.NotNull()
    com.passports.data.local.dao.PassportsDao dao) {
        super();
    }
    
    private final double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        return 0.0;
    }
}