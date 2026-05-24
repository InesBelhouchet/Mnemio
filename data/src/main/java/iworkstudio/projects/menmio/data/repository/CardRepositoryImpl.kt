package iworkstudio.projects.menmio.data.repository

import iworkstudio.projects.menmio.domain.CardRepository
import iworkstudio.projects.menmio.domain.model.FlashCard

class CardRepositoryImpl : CardRepository {
    override suspend fun getFlashCards(): List<FlashCard> = listOf()
}
