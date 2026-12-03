package fr.uge.legoandbeer;

import java.util.Locale;
import java.util.Objects;


public sealed interface Article permits Lego,Beer{
	public static Article parseArticle(String line) {
		Objects.requireNonNull(line);
		String[] tab = line.split(",",-1);
		
		if(tab.length != 3) {
			throw new IllegalArgumentException();
		}
		if(!tab[0].toLowerCase().equals("beer") && !tab[0].toLowerCase().equals("lego") ) {
			throw new IllegalArgumentException();
		}
		

		int value =  Integer.parseInt(tab[1]);
		String nom  = tab[0].toLowerCase();
		return switch(nom) {
		case "lego" -> new Lego(value, tab[2]);
		case "beer" -> new Beer(value, BeerKind.valueOf(tab[2].toUpperCase(Locale.ROOT)));
		default -> null;
		};

	}
}
