package cinema.app.demo.movies.domain.model;

import java.util.Objects;
import java.util.UUID;

public class Genre {
    private final UUID id;
    private String name;


    //private constructor
    private Genre(UUID id, String name)
    {
        this.id = Objects.requireNonNull(id, "Incorrect movie ID");;
        setGenreData(name);
    }


    //create method
    public static Genre create(UUID id, String name)
    {
        return new Genre(UUID.randomUUID(), name);
    }

    //change db record to entity
    public static Genre reconstitute(UUID id, String name)
    {
        return new Genre(id, name);
    }


    //Update genre name
    public void updateGenre(String name)
    {
        setGenreData(name);
    }



    //Set genre data
    public void setGenreData(String name)
    {
       
        if(name == null)
        {
            throw new IllegalArgumentException("Incorrect genre name");
        }

        String nameTrimmed = name.trim();

        if(nameTrimmed.length() < 3 || nameTrimmed.length() > 60)
        {
            throw new IllegalArgumentException("Incorrect genre name");
        }

        this.name = nameTrimmed;
    }


    //getters
    public UUID getId() {return id;}
    public String getName() {return name;}


    @Override
    public boolean equals(Object obj) {
        if(this == obj)
        {
            return true;
        }
        if(!(obj instanceof Genre genre)) 
        {
            return false; 
        }
            
        return id.equals(genre.id);
    }


    @Override
    public int hashCode(){
        return Objects.hash(id);
    }
}
