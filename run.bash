gradle build -x test
java -jar build/libs/CS2Project-AutocompleteMe.jar "src/main/resources/autocomplete/$1" "$2"