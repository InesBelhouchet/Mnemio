package iworkstudio.projects.menmio.domain

import iworkstudio.projects.menmio.domain.model.FlashCard

interface CardRepository {
    suspend fun getFlashCards(): List<FlashCard>
}
