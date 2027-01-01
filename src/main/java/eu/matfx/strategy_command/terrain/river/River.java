package eu.matfx.strategy_command.terrain.river;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class River 
{
	
	private final String name;
	
	private final List<RiverSection> sections = new ArrayList<RiverSection>();
	

	public River(String name)
	{
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public List<RiverSection> getSections() {
		return Collections.unmodifiableList(sections);
	}

	public void addSection(RiverSection riverSection)
	{
		this.sections.add(riverSection);
	}
	
	
}
