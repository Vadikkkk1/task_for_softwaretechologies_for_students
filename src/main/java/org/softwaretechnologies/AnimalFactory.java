package org.softwaretechnologies;

import org.softwaretechnologies.animals.Animal;
import org.softwaretechnologies.animals.AnimalType;
import org.softwaretechnologies.animals.Cat;
import org.softwaretechnologies.animals.Cow;
import org.softwaretechnologies.animals.Dog;

public class AnimalFactory {

    /**
     * Метод для создания животных по типу
     * @param name - имя животного
     * @param type - тип животного
     * @return животное, соответствующее каждому из типов.
     */


    public static Animal createAnimal(String name, AnimalType type) {
        if (type == null) {
            throw new IllegalArgumentException("Неизвестный тип животного: null");
        }
        switch (type) {
            case CAT:
                return new Cat(name);
            case DOG:
                return new Dog(name);
            case COW:
                return new Cow(name);
            default:
                throw new IllegalArgumentException("Неизвестный тип животного: " + type);
        }
    }
}
