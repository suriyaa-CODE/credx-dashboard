import { Component, EventEmitter, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-filter-bar',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './filter-bar.component.html',
  styleUrls: ['./filter-bar.component.css']
})
export class FilterBarComponent {
  searchTerm = '';
  workModeFilter: 'All' | 'Remote' | 'Onsite' | 'Hybrid' = 'All';
  locationFilter = 'All';
  visaSponsorshipOnly = false;
  sortBy: 'score' | 'date' | 'company' = 'score';

  @Output() filterChange = new EventEmitter<any>();

  onFilterChange() {
    this.filterChange.emit({
      searchTerm: this.searchTerm,
      workMode: this.workModeFilter,
      location: this.locationFilter,
      visaSponsorshipOnly: this.visaSponsorshipOnly,
      sortBy: this.sortBy
    });
  }
}
