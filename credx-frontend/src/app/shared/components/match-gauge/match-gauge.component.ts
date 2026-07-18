import { Component, Input, OnInit, ElementRef, ViewChild, AfterViewInit } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-match-gauge',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './match-gauge.component.html',
  styleUrls: ['./match-gauge.component.css']
})
export class MatchGaugeComponent implements OnInit, AfterViewInit {
  @Input() score: number = 0;
  @Input() size: number = 120;
  
  public color: string = '#22c55e'; // green by default
  public circumference: number = 0;
  public strokeDashoffset: number = 0;
  public radius: number = 0;

  ngOnInit() {
    this.updateColor();
    this.radius = (this.size / 2) - 10;
    this.circumference = 2 * Math.PI * this.radius;
    // initial offset is full
    this.strokeDashoffset = this.circumference;
  }

  ngAfterViewInit() {
    // animate after a small delay
    setTimeout(() => {
      const offset = this.circumference - (this.score / 100) * this.circumference;
      this.strokeDashoffset = offset;
    }, 100);
  }

  private updateColor() {
    if (this.score < 40) {
      this.color = '#ef4444'; // red
    } else if (this.score < 70) {
      this.color = '#eab308'; // yellow
    } else {
      this.color = '#22c55e'; // green
    }
  }

  get strokeWidth(): number {
    return Math.max(4, this.size * 0.08);
  }
}
