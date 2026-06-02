@GetMapping("/{id}")
public ResponseEntity<Autor> getAutorById(@PathVariable Long id) {
    return autorService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}