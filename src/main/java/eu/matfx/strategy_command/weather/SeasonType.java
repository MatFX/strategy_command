package eu.matfx.strategy_command.weather;

public enum SeasonType {
	
	WINTER,
	
	SPRING,
	
	SUMMER,
	
	AUTUMN;
	
	/**
	 * für die Südhalbkugel
	 * @return
	 */
	public SeasonType reverse() {
        return switch (this) {
            case SPRING -> AUTUMN;
            case SUMMER -> WINTER;
            case AUTUMN -> SPRING;
            case WINTER -> SUMMER;
        };
    }

}
