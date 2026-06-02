public Optional<Autor> findById(Long id) {
    return autorRepository.findById(id);
}