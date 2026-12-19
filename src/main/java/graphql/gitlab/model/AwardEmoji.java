package graphql.gitlab.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Name;

/**
 * An emoji awarded by a user
 */
@Name("AwardEmoji")
public class AwardEmoji {

    /**
     * Emoji name.
     */
    private String name;

    public String getName() {
        return name;
    }

    public AwardEmoji setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        AwardEmoji other = (AwardEmoji) obj;
        return Objects.equals(name, other.name);
    }

    @Override
    public String toString() {
        return "AwardEmoji [name=" + name + "]";
    }

}
