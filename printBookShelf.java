void printBookShelf(Library library) {
Shelf shelf = library.getManager().getStorage().getShelf();
System.out.println(shelf.getId());
}
