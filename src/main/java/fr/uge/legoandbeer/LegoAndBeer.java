package fr.uge.legoandbeer;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class LegoAndBeer {
	
	private LegoAndBeer() {
		
	}
	
	public static void main(String[] args) {
		if(args.length != 1) {
			System.err.print("Usage:");
			System.exit(1);
		}

		
		try {
			var path = Path.of(args[0]);
			var articles = LegoAndBeer.readArticlesFromFile(path);
			LegoAndBeer.printReceipt(articles);

		}	catch( IOException  | IllegalArgumentException e) {
			//System.err.print(e.getMessage());
			System.err.print("notanarticle");
			System.exit(1);
		}
		
	}
	
	private static boolean isLego(Article a) {
		return switch(a) {
		case Lego _ -> true;
		case Beer _ -> false;
		};
	}
	
	public static long printReceipt(List<Article> articles){
		long sum = 0;
		for(var a : articles) {
			sum += switch(a) {
			case Lego l -> (long)l.quantity() * l.name().length() * 20;
			case Beer b -> {
				if(b.kind() == BeerKind.BLONDE) {
					yield b.quantity();
				}
				yield 3L * b.quantity();
			}
		};
		}
		System.out.println("sum: " + sum);
		
		//articles.stream()
		//.collect(Collectors.partitioningBy( s -> isLego(s) )).get(true).stream().map(p ->  switch(p) {
		//case Lego l -> l;
		//case Beer _  -> null;
		//}).max( Comparator.comparingLong(t -> (long)  t.name().length() * 20L)).ifPresent( x -> System.out.println("max lego: " + x.name()));;
		//System.out.println(valeur);
		articles.stream().flatMap(p -> switch(p) {
		case Lego l -> Stream.of(l);
		case Beer _ -> Stream.of();
		}).max(Comparator.comparingLong(t -> (long)  t.name().length() * 20L)).ifPresent( x -> System.out.println("max lego: " + x.name()));;

		return sum;
		}

	public static List<Article> readArticlesFromFile(Path path) throws IOException {
		String line;
		LinkedList<Article> lst = new LinkedList<>();
		try (var reader = Files.newBufferedReader(path)){
			while((line = reader.readLine()) != null) {
				if(!line.isBlank()) {
					lst.add(Article.parseArticle(line));
				}
			}
			
		}
		
		return List.copyOf(lst);
	}
}
